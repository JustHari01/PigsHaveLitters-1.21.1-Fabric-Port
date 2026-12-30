# Pigs Have Litters (UNOFFICIAL)

An independent Fabric 1.21.1 port of [Pigs Have Litters by Pepperoni__Jabroni__](https://github.com/Pepperoni-Jabroni/PigsHaveLitters/tree/d0dd809fca62f10f681c71847972a62bebea969e). This source distribution uses the upstream repository LICENSE (Mozilla Public License 2.0). The original metadata listed MIT. See LICENSE for terms.

Pig breeding produces two to six piglets by default. Each breeding event makes one weighted selection, including the vanilla baby in the total. Default probabilities are 30% for two, 50% for three, 15% for four, 4% for five and 1% for six.

Install on the server or in singleplayer with Fabric Loader 0.16.14 or newer, Fabric API and Java 21. Cloth Config is optional. Edit config/pigs_have_litters.json5 with Cloth Config installed, or use Mod Menu with Cloth Config in singleplayer. Set litterSizingChances to a comma-separated list of percentage:count pairs totalling 100. For example, 100:5 always gives five piglets. Counts must be 1 to 64. Invalid entries fall back to defaults.

Port changes include the 1.21.1 build, one roll per litter, guarded configuration parsing and optional integration checks. Build using Gradle 8.14.3 and JDK 21 with `gradle build`.

AI tools assisted with porting, testing and documentation.
