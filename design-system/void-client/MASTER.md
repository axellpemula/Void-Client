# Void Client — Interface system

## Direction

**Void Field Kit**: a compact, field-ready control surface for a Minecraft client mod. It should feel at home beside Minecraft's pixel inventory and world geometry—not like a floating web dashboard. The live world stays visible behind a calm scrim; opaque, legible surfaces carry controls. One ember-red action accent identifies Void; green, amber, cyan, and violet are reserved for semantic state and the existing user-selectable accent variants.

## Tokens

| Role | Default | Use |
| --- | --- | --- |
| Void / ink | `#0D1014` | Main window surface |
| Raised surface | `#1B2026` | Cards, list rows, selected inventory regions |
| Hover surface | `#272E35` | Pointer feedback |
| Recessed surface | `#11161B` | Search and value inputs |
| Header / slate | `#1D2228` | Window title bars and workspace chrome |
| Ember / action | `#B83A4B` | Primary actions and selected navigation |
| Ember / focus | `#E16A77` | Focus, selected-state edge, short status marks |
| Border / quiet | `#303840` | Low-emphasis divisions |
| Text / primary | `#F4F2EC` | Main labels and values |
| Text / secondary | `#CBD0D3` | Supporting labels |
| Text / muted | `#9AA2AA` | Hints and secondary metadata |
| Status / success | `#23D17B` | Confirmed enabled/healthy state (always paired with text/shape) |
| Status / warning | `#FFBC3B` | Caution, durability, resource counts |

Minecraft's bundled font is retained for legibility, localization, and platform consistency. Use its bold weight for hierarchy and compact monospaced-looking text only for coordinates, counts, keybinds, and IDs. Prefer short sentence-case labels. The active theme setting may vary the accent hue, but keeps the neutral surface and type system consistent.

## Layout and interaction

- Use a clear title bar, one primary work area, and a secondary rail only when it adds a real task (player preview, filters, or contextual actions).
- Inventory work is grid-first: preserve native item icons and slot affordances, show page/filter/search state close to the grid, and keep deposit/sort controls adjacent to the inventory they affect.
- Build Studio is a catalog-to-preview workflow: discovery and filters left, a stable 3D inspection stage right, materials and placement actions in the context of the selected structure.
- The radial wheel is an in-world command palette: preserve the live scene, use motion only to track pointer selection, distinguish current state with a clear mark, and keep the center as a useful page/action label.
- HUD edit mode keeps the game readable, gives selection and snap state a distinct outline, and exposes concise controls without covering the work surface.
- Keep controls comfortably clickable at Minecraft's GUI scale; never encode enabled/disabled or warning state with hue alone. Maintain keyboard and mouse parity, predictable Escape/back behavior, and useful tooltip text.
- Animation is short and action-linked (open, select, toggle); no decorative looping or large glows. Reduced visual noise takes priority over ornamental overlays.

## Screen sketches

```text
Dashboard (center workspace, category rail, optional player dock)
┌ Void Client · version / theme swatches / close ───────────────────┐
│ category + search │ active page / modules + settings │ player    │
│                   │                                    │ vitals    │
└───────────────────────────────────────────────────────────────┘

Void Backpack (items lead; player bag remains a secondary source)
┌ Void Backpack · usage / dashboard / language / close ────────────┐
│ page tabs · filters · search        │ sort / deposit / options   │
│ 5×9 dimensional item grid           │ player inventory + hotbar │
└──────────────────────────────────────┴───────────────────────────┘

Build Studio (catalog-to-inspection flow)
┌ House Builder · mode / close ────────────────────────────────────┐
│ category / filters / structure list │ 3D preview / materials     │
│                                     │ rotate / inspect / place   │
└─────────────────────────────────────┴────────────────────────────┘

Radial Wheel (transparent in-world overlay)
          [command] [command]
    [command]   selected   [command]
          [page / key hint]
```

## Anti-patterns for this product

No frosted-glass metaphors, gradients as surface decoration, full-screen blur, stacked glows, excessive rounded pills, emoji as control icons, or tiny low-contrast metadata. Keep Minecraft's native item art and preserve the player's situational awareness. Use a color accent only when it communicates selection, action, or status.
