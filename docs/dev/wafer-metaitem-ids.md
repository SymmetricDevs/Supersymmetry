# Wafer item IDs

`groovy/preInit/RegisterMetaItems.groovy`

Most wafer-stage items are not given IDs by hand. `registerWaferSteps(name, count, opts)` appends names to
`toadd_list`, and the list is numbered from **8250** in order, skipping 8975–9000 (sputtering targets and
crops) by jumping to 11000. An item's ID is therefore its position in that list.

`registerWaferSteps` adds, in this order: `step_<start>` … `step_<count>` (start defaults to 2), then for
each step listed in an option the intermediates it names:

| Option | Adds |
|---|---|
| `photoresist` | `.coated`, `.exposed` |
| `liftoff` | `.deposited` (list the step in `photoresist` too) |
| `bsg` / `psg` | `.bsg` / `.psg` (diffusion doping glass) |
| `ashed` | `.ashed` |
| `trilayer` | `.hardmasked`, `.ibarc`, `.developed`, `.etched` |
| `mandrel` | `.mandrel` |
| `mask: true` | `mask_set.<name>` |

**Changing the count of any registered chain shifts the ID of every item after it**, which swaps items in
existing saves (a player's step-7 wafer becomes someone else's step-9 wafer).

## Changing a chain without shifting IDs

* Keep the chain's total slot count the same. Register the new steps and fill the remaining slots with the
  new variants by hand (see the multijunction block for an example).
* Append any extra items just before the `log.infoMC("adding " + toadd_list.size() ...)` line, so they take
  new IDs at the end.
* Hand-assigned items (`addItem(id, name)`) need a free ID. Check for duplicates, and avoid reusing IDs that
  were live in a released version: old saves may still hold those items.
* Renaming an item in place (same slot) keeps its ID, so existing items turn into the new item.

## Each new item needs

* `resources/gregtech/models/item/metaitems/<name>.json`, texture path with `/` for `.`
* a texture under `resources/gregtech/textures/items/metaitems/`
  (wafers: `tools/wafer_textures/generate.py`)
* `metaitem.<name>.name` in `en_us.lang` (and other languages where possible)
