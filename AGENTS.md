# Void Client agent notes

## UI and HUD work

- Read `design-system/void-client/MASTER.md` before changing GUI, HUD, or screen rendering.
- Project-local design references are vendored in `.agents/skills/`: `frontend-design`, `impeccable`, `taste-skill`, `ui-ux-pro-max`, and the `antislop*` skills. Use their relevant design and review guidance; keep web-only recipes and tooling scoped to web projects.
- This is a Fabric Minecraft mod with custom Java `GuiGraphics` rendering, not a browser UI. Preserve existing feature behavior, input routing, multiplayer sync, Minecraft item rendering, and version compatibility. Reuse `CrimsonTheme` and existing `GuiCompat`/`ClientCompat` boundaries rather than introducing web dependencies or bypassing compatibility wrappers.
- Keep the world legible behind menus, prefer compact high-contrast surfaces and meaningful accent/status colors, and keep mouse and keyboard behavior aligned.
