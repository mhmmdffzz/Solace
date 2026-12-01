; Inno Setup script for Solace (Windows x64).
;
; Local build (after `gradlew.bat :desktopApp:createDistributable`):
;   iscc /DAppVersion=1.9.35 installer\solace.iss

#ifndef AppName
  #define AppName "Solace"
#endif
#ifndef AppVersion
  #define AppVersion "1.9.35"
#endif
#ifndef AppExe
  #define AppExe "BitChord.exe"
#endif
#ifndef AppDir
  #define AppDir "..\desktopApp\build\compose\binaries\main\app\Solace"
#endif
#ifndef OutputDir
  #define OutputDir "Output"
#endif
#ifndef RepoUrl
  #define RepoUrl "https://github.com/mhmmdffzz/Solace"
#endif

[Setup]
AppId={{A4E91C72-8B3D-4C6E-9F12-7D5C3B1E8A40}
AppName={#AppName}
AppVersion={#AppVersion}
AppPublisher=mhmmdffzz
AppPublisherURL={#RepoUrl}
AppSupportURL={#RepoUrl}/issues
DefaultDirName={autopf}\{#AppName}
DefaultGroupName={#AppName}
DisableProgramGroupPage=yes
PrivilegesRequired=lowest
PrivilegesRequiredOverridesAllowed=dialog
ArchitecturesAllowed=x64compatible
ArchitecturesInstallIn64BitMode=x64compatible
MinVersion=10.0
OutputDir={#OutputDir}
OutputBaseFilename=Solace-{#AppVersion}-windows-x64-setup
Compression=lzma2/fast
SolidCompression=no
WizardStyle=modern
SetupIconFile=..\desktopApp\packaging\icons\AppIcon.ico
UninstallDisplayIcon={app}\Solace.ico
CloseApplications=yes

[Tasks]
Name: "desktopicon"; Description: "{cm:CreateDesktopIcon}"; GroupDescription: "{cm:AdditionalIcons}"; Flags: unchecked

[Files]
Source: "{#AppDir}\{#AppExe}"; DestDir: "{app}"; Flags: ignoreversion
Source: "{#AppDir}\app\*"; DestDir: "{app}\app"; Flags: ignoreversion recursesubdirs createallsubdirs
Source: "{#AppDir}\runtime\*"; DestDir: "{app}\runtime"; Flags: ignoreversion recursesubdirs createallsubdirs
Source: "..\desktopApp\packaging\icons\AppIcon.ico"; DestDir: "{app}"; DestName: "Solace.ico"; Flags: ignoreversion
Source: "..\README.md"; DestDir: "{app}"; Flags: ignoreversion
Source: "..\LICENSE"; DestDir: "{app}"; Flags: ignoreversion

[Icons]
Name: "{group}\{#AppName}"; Filename: "{app}\{#AppExe}"; IconFilename: "{app}\Solace.ico"
Name: "{group}\Uninstall {#AppName}"; Filename: "{uninstallexe}"; IconFilename: "{app}\Solace.ico"
Name: "{autodesktop}\{#AppName}"; Filename: "{app}\{#AppExe}"; IconFilename: "{app}\Solace.ico"; Tasks: desktopicon

[Run]
Filename: "{app}\{#AppExe}"; Description: "{cm:LaunchProgram,{#AppName}}"; Flags: nowait postinstall skipifsilent
