plugins {
  id("dev.kikugie.stonecutter")
  id("co.uzzu.dotenv.gradle") version "4.0.0"
}

stonecutter active "latest-fabric"

// See https://stonecutter.kikugie.dev/wiki/config/params
stonecutter parameters {
  val (version, loader) = current.project.split('-', limit = 2)

  // Makes version- and loader-specific properties apply from `stoncutter.properties.toml`
  properties {
    tags(version, loader)
  }

  // Adds constants to Stonecutter comments (i.e. for `//? if fabric {...`)
  constants {
    match(loader, "fabric", "neoforge")
  }

  swaps["mod_version"] = "\"${properties["mod.version"]}\";"
  swaps["minecraft"] = "\"${node.metadata.version}\";"
  constants["release"] = properties["mod.id"] != "save_my_cooldowns"
  targets["fapi"] = properties.getOrNull("deps.fabric_api") ?: "0"

  replacements {
    string(current.parsed >= "1.21.11") {
      replace("ResourceLocation", "Identifier")
    }
    string(current.parsed >= "1.21.11") {
      replace("import org.jetbrains.annotations.NotNull;", "import org.jspecify.annotations.NonNull;")
    }
    string(current.parsed >= "1.21.11") {
      replace("@NotNull ", "@NonNull ")
    }

    string(current.parsed >= "26.1") {
      replace("classTweaker v2 named", "classTweaker v2 official")
    }
  }
}
