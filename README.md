<p align="center">
  <img src="assets/rsadvanced-icon.png" alt="RS Advanced logo" width="256">
</p>

# RS Advanced

An addon for **Refined Storage 2** that adds infinite resource storage, chunk loading, and portable network devices.

## Features

- [Infinite storage](#infinite-storage) — endless cobblestone and water from cells or standalone storage blocks.
- [Network Anchor](#network-anchor) — keeps chunks containing connected RS nodes loaded.
- [Network Terminal](#network-terminal) — opens an RS Grid from any dimension using a Network Card.
- [Network Mining Tool](#network-mining-tool) — mines areas or ore veins and can send drops directly to RS storage.

## Infinite storage

Cobblestone and water are available in two forms:

- **Infinite Cell** — insert it into a standard **Disk Drive** on a powered RS network.
- **Infinite Storage Block** — place it and connect it directly to the network. No Disk Drive is needed.

Both supply their resource through the Grid and automation without needing to be filled.
They accept the same resource back without accumulating it. Infinite sources are marked with **∞**;
ordinary disks keep their normal storage behavior and priorities.

Craft an **Infinite Storage Part** from a 64K Storage Part and a Nether Star. For a cell,
combine it with a Storage Housing and cobblestone or a water bucket. For a storage block,
use the part and the resource with a Machine Casing, Quartz Enriched Iron, and Redstone.

Infinite cells and storage blocks appear in the Refined Storage creative tab. A small icon in the
lower-right corner shows the resource in your inventory and in **JEI**, **EMI**, and **REI**.
Each datapack resource has its own entry. Hold Shift over a cell to view its help tooltip.

![Resource icons on infinite cells and storage blocks in the inventory and JEI](assets/cell-resource-icons.png)

### Custom resources

Datapacks can add more infinite item and fluid sources. The [lava datapack example](examples/lava-datapack)
adds both a lava cell and a lava storage block. Copy the `lava-datapack` folder into your world's
`datapacks` directory. Restart the server or reopen the world after adding or changing definitions.

## Network Anchor

Network Anchors keep connected machines working while you are away. Each dimension needs
its own anchor. Energy use grows with the loaded area; the default limit is 256 chunks.
Loading stops if the network runs out of energy or exceeds the configured limit.

Craft an anchor with a Machine Casing in the center, Advanced Processors in the corners,
and Ender Pearls on the four sides. Its screen shows the state, area, cost, and role, and lets
you enable the anchor or display the loaded area. Access follows the network's security settings.

## Network Terminal

Right-click a **Network Receiver** with a standard RS **Network Card** to bind the card.
Then **Shift + right-click** with the Network Terminal to install or remove the card.

With the card installed, **right-click** to open the Grid for storage and autocrafting.
The terminal can connect from any dimension while the receiver's chunk is loaded and the
network is powered. The terminal needs charge when energy is enabled, and operations follow
the network's permissions.

## Network Mining Tool

**Right-click** with the tool to install or remove an optional Network Card bound to a receiver.
When the tool has a working connection and permission to insert, it sends mined drops to RS storage.
If the network only accepts part of a drop, the rest goes into your inventory when there is room
or falls to the ground. The tool can mine without a connection, with drops falling normally.

Press **`V`** while holding the tool to open its module settings. Choose a **1×1**, **3×3**, or
**5×5** mining area and a speed mode (**Normal**, **Slow**, **Fast**, or **Off**). Vein mining
is a separate toggle and can be disabled by the server. The tool runs on its own FE charge
and holds **400,000 FE** by default.

## Configuration

Configure the Network Anchor and Network Mining Tool through **Mod Menu → RS Advanced** on Fabric
or **Mods → RS Advanced → Config** on NeoForge. For dedicated servers, edit `config/rsadvanced.toml`
on Fabric or `config/rsadvanced-common.toml` on NeoForge.

Changes apply after restarting the server or reopening a single-player world.
On multiplayer servers, the server's settings determine gameplay.

## Installation

For **Minecraft 1.21.1** with **NeoForge 21.1.252+** or **Fabric Loader 0.17.2+**. Requires Java 21.

Install RS Advanced on both the client and server, together with:

- **Refined Storage 2.0.9** and its required dependencies.
- **Architectury API 13.0.11+**.
- **Fabric API** for the Fabric version.
- **Cloth Config 15.0.140+** for the Fabric version (bundled with Refined Storage 2.0.9).
- Optional **Mod Menu** on Fabric to access the configuration screen.

**JEI**, **EMI**, and **REI** are optional. RS Advanced works on clients and servers without any of them.

Use the release JAR matching your loader. Forge is not supported.

Licensed under the [MIT License](LICENSE).
