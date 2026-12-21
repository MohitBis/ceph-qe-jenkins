def logLevel = ["ERROR", "INFO", "DEBUG"]
def buildType = ["IBM", "RH"]
def buildVersion = ["10.0", "9.2", "9.1", "9.0", "8.1", "8.0", "7.1", "7.0"]
def rhelVersion = ["rhel-10", "rhel-9"]
def release = ["stable", "nightly", "rc", "released", "respin"]

pipelineJob("baremetal-manual-executor") {
    displayName("Baremetal - Manual Test Executor")
    description("Run one cephci suite against an existing baremetal cluster. Does not create or destroy VMs.")

    definition {
        cpsScm {
            scm {
                git {
                    remote {
                        url("https://github.com/ibmstorage/ceph-qe-jenkins.git")
                        credentials("ceph-qe-sa-pat")
                    }
                    branch("*/main")
                }
            }
            scriptPath("jobs/pipelines/baremetal_manual_executor/Jenkinsfile")
            lightweight(false)
        }

        parameters {
            stringParam("PREFIX", "bm", "Prefix for the run directory")
            stringParam("CEPHCI_REPO", "https://github.com/red-hat-storage/cephci.git", "Ceph CI git repo")
            stringParam("BRANCH", "main", "Ceph CI git branch")
            choiceParam("CLOUD_TYPE", ["baremetal"], "Existing hardware. Hosts come from GLOBAL_CONF.")
            choiceParam("LOG_LEVEL", logLevel, "Ceph CI log level")
            choiceParam("BUILD_VERSION", buildVersion, "Ceph version")
            choiceParam("RHEL_VERSION", rhelVersion, "RHEL version")
            choiceParam("BUILD_TYPE", buildType, "RH or IBM build")
            choiceParam("RELEASE", release, "Manifest release section")
            stringParam("REPO", "", "Repository for RPM builds. Empty uses the manifest repo.")
            stringParam("HOTFIX_REPO", "", "Hotfix repo")
            stringParam("CONTAINER_IMAGE", "", "Container image URL. Empty uses the manifest image.")
            stringParam("SUITE", "", "Ceph CI suite path")
            stringParam("GLOBAL_CONF", "", "Baremetal cluster conf (nodes, root_private_key, networks)")
            stringParam("INVENTORY", "", "Ceph CI inventory file passed to run.py")
            booleanParam("ENABLE_FIPS_MODE", false, "Enable FIPS mode")
            booleanParam("ENABLE_FIREWALL", false, "Enable firewall")
            booleanParam("SKIP_SUBSCRIPTION", true, "Disable registering hosts with the RHEL CDN")
            booleanParam("SKIP_SOS_REPORT", true, "Uncheck to collect an SOS report")
            booleanParam("ENABLE_REPORT_PORTAL", false, "Update results to Report Portal")
            booleanParam("ENABLE_GSHEET", false, "Update results to GSheet")
            stringParam("CUSTOM_CONFIG", "", "Comma-separated key=value pairs")
            stringParam("ADDITIONAL_ARGS", "", "Additional cephci arguments, comma-separated key=value")
            stringParam("EMAIL_ADDRESS", "", "Email address")
        }
    }
}
