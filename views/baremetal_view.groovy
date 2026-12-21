listView("Baremetal") {
    description("Baremetal seed, test pipeline executor, and manual executor")
    columns {
        status()
        buildButton()
        lastBuildConsole()
        name()
        progressBar()
        lastFailure()
        lastSuccess()
        lastDuration()
        configureProject()
        disableProject(icon = true)
    }
    jobs {
        regex("baremetal-.*")
    }
}
