package com.tidal.sdk.plugins

import org.gradle.api.Project
import org.gradle.kotlin.dsl.withType
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

internal class ConfiguresKotlinCompiler : (Project) -> Unit {

    override fun invoke(target: Project) =
        with(target) {
            tasks.withType<KotlinCompile>().configureEach {
                compilerOptions {
                    freeCompilerArgs.add("-Xjvm-default=all")
                    // Kotlin 2.4 prefixes the default module name with the root project
                    // (KT-69701), which renames internal and serializer members such as
                    // write$Self$<module> in the published binaries. Keep the pre-2.4 name.
                    val variant =
                        name.removePrefix("compile").removeSuffix("Kotlin").replaceFirstChar {
                            it.lowercase()
                        }
                    moduleName.set(
                        if (variant.isEmpty()) project.name else "${project.name}_$variant"
                    )
                }
            }
        }
}
