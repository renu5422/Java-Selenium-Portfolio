JDK Setup for this Project

This project can use the extracted Red Hat OpenJDK available at:

C:\jdk8u392-redhat

DO NOT change system-wide environment variables unless you want a permanent change. The steps below show how to use this JDK for the current shell session, for VS Code (workspace), and for IntelliJ.

1) Temporary (current PowerShell session only)

Run these commands in PowerShell (session only):

```powershell
$env:JAVA_HOME = 'C:\jdk8u392-redhat'
$env:Path = "$env:JAVA_HOME\bin;$env:Path"
java -version
```

Close the terminal to discard these session changes.

2) VS Code (workspace-only)

We added a workspace setting that points VS Code's Java support to this JDK. No system changes required. If you prefer to configure manually:

- Open the Command Palette -> Preferences: Open Workspace Settings (JSON)
- Add or confirm:

```json
{
  "java.home": "C:\\jdk8u392-redhat",
  "java.configuration.runtimes": [
    {
      "name": "JavaSE-1.8",
      "path": "C:\\jdk8u392-redhat",
      "default": true
    }
  ]
}
```

Restart VS Code (or reload the window) so the Java extension picks up the new runtime.

3) IntelliJ IDEA (project-level)

- File -> Project Structure -> SDKs -> Click `+` -> JDK -> Point to `C:\jdk8u392-redhat`
- Then select the added SDK as the Project SDK or configure it per-module or per-run-configuration.

4) Maven/Gradle / CLI

If you run build tools in the same PowerShell session where you set `JAVA_HOME` above, they will use this JDK. Example:

```powershell
mvn -v
# or
gradle -v
```

5) If you only need a subset of JDK files in the repo

Avoid copying the whole JDK into the repository. Instead, copy only what you need into a `tools/` folder, or reference the JDK path as above.

6) Reverting

- Close terminals/IDE sessions to remove session-only environment changes.
- To remove the workspace setting, delete or edit `.vscode/settings.json`.

Questions or preference for a different workspace path? I can update the workspace settings accordingly.