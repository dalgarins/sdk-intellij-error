package co.anbora.labs.poc

import com.intellij.openapi.project.Project
import com.intellij.openapi.roots.AdditionalLibraryRootsProvider
import com.intellij.openapi.roots.SyntheticLibrary
import java.util.Collections

class PocAdditionalLibrary: AdditionalLibraryRootsProvider() {

    override fun getAdditionalProjectLibraries(project: Project): MutableCollection<SyntheticLibrary> {
        return Collections.emptyList()
    }
}