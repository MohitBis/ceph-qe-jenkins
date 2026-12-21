def logLevel = ["ERROR", "INFO", "DEBUG"]
def buildType = ["IBM", "RH"]
def buildVersion = ["10.0", "9.2", "9.1", "9.0", "8.1", "8.0", "7.1", "7.0"]
def rhelVersion = ["rhel-10", "rhel-9"]
def release = ["stable", "nightly", "rc", "released", "respin"]
def jobKey = ["bvt", "sanity", "regression", "extended_regression"]

pipelineJob("baremetal-test-pipeline-executor") {
    displayName("Baremetal - Test Pipeline Executor")
    description("Run a metadata suite list (bvt, sanity, regression) on an existing baremetal cluster. Does not create or destroy VMs.")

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
            scriptPath("jobs/pipelines/baremetal_pipeline_executor/Jenkinsfile")
            lightweight(false)
        }

        parameters {
            choiceParam("JOB", jobKey, "Metadata job key whose suite list is executed")
            stringParam("FG", "common", "Metadata focus group (metadata/<release>/<fg>.yaml)")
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
            stringParam("GLOBAL_CONF", "", "Baremetal cluster conf applied to every suite")
            stringParam("INVENTORY", "", "Ceph CI inventory file passed to run.py")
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
