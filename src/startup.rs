//! Launch Solace automatically when Windows starts (`HKCU\...\Run`, per-user, no admin).

pub const MINIMIZED_FLAG: &str = "--minimized";

/// Whether this process was started with `--minimized` (e.g. from Windows startup).
pub fn launched_minimized() -> bool {
    std::env::args_os().any(|a| a == MINIMIZED_FLAG)
}

#[cfg(windows)]
mod platform {
    use windows::Win32::System::Registry::{HKEY_CURRENT_USER, REG_SZ, RRF_RT_REG_SZ, RegDeleteKeyValueW, RegGetValueW, RegSetKeyValueW};
    use windows::core::{PCWSTR, w};

    const RUN_KEY: PCWSTR = w!(r"Software\Microsoft\Windows\CurrentVersion\Run");
    const VALUE_NAME: PCWSTR = w!("Solace");

    /// Returns `(enabled, start_minimized)` as currently stored in Windows Registry.
    pub fn read_state() -> (bool, bool) {
        let mut buf = [0u16; 1024];
        let mut len = (buf.len() * 2) as u32;
        let r = unsafe {
            RegGetValueW(
                HKEY_CURRENT_USER,
                RUN_KEY,
                VALUE_NAME,
                RRF_RT_REG_SZ,
                None,
                Some(buf.as_mut_ptr().cast()),
                Some(&mut len),
            )
        };
        if !r.is_ok() || len < 2 {
            return (false, false);
        }
        let val = String::from_utf16_lossy(&buf[..(len as usize / 2).saturating_sub(1)]);
        let trimmed = val.trim();
        if trimmed.is_empty() {
            (false, false)
        } else {
            (true, trimmed.contains(super::MINIMIZED_FLAG))
        }
    }

    pub fn set(enabled: bool, minimized: bool) -> anyhow::Result<()> {
        if !enabled {
            let r = unsafe { RegDeleteKeyValueW(HKEY_CURRENT_USER, RUN_KEY, VALUE_NAME) };
            // Error 2 = ERROR_FILE_NOT_FOUND (already removed).
            if r.is_ok() || r.0 == 2 {
                return Ok(());
            }
            anyhow::bail!("couldn't remove Windows startup entry (error {})", r.0);
        }
        let exe = std::env::current_exe()?;
        let cmd = if minimized {
            format!("\"{}\" {}", exe.display(), super::MINIMIZED_FLAG)
        } else {
            format!("\"{}\"", exe.display())
        };
        let data: Vec<u16> = cmd.encode_utf16().chain(Some(0)).collect();
        let r = unsafe {
            RegSetKeyValueW(
                HKEY_CURRENT_USER,
                RUN_KEY,
                VALUE_NAME,
                REG_SZ.0,
                Some(data.as_ptr().cast()),
                (data.len() * 2) as u32,
            )
        };
        if r.is_ok() {
            Ok(())
        } else {
            anyhow::bail!("couldn't save Windows startup entry (error {})", r.0)
        }
    }
}

#[cfg(not(windows))]
mod platform {
    pub fn read_state() -> (bool, bool) {
        (false, false)
    }

    pub fn set(_enabled: bool, _minimized: bool) -> anyhow::Result<()> {
        Ok(())
    }
}

pub use platform::{read_state, set};
