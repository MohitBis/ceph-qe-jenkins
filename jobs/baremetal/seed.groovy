package io.jenkins.plugins.casc

// Baremetal controller seed. Generates only:
//   baremetal-test-pipeline-executor
//   baremetal-manual-executor
// and the Baremetal view. Jobs and views not created by this run are removed.
//
// First time, from the existing seed job:
//   JOBS=true  JOBS_PATH=jobs/baremetal/seed.groovy
//   VIEWS=false
// Then run baremetal-seed.

def job = freeStyleJob('baremetal-seed') {
    displayName('Baremetal seed (pipeline executor and manual executor only)')

    label("infra")

    wrappers {
        preBuildCleanup()
    }

    parameters {
        stringParam('JOBS_REPOSITORY', 'https://github.com/ibmstorage/ceph-qe-jenkins.git', 'Jobs repository to clone')
        stringParam('JOBS_REPOSITORY_BRANCH', 'main', 'Branch to checkout')
    }

    scm {
        git {
            branch('${JOBS_REPOSITORY_BRANCH}')
            remote {
                name('origin')
                url('${JOBS_REPOSITORY}')
                credentials('ceph-qe-sa-pat')
            }
        }
    }

    steps {
        dsl {
            // Includes this seed file so DELETE does not remove baremetal-seed.
            external('jobs/baremetal/*.groovy')
            additionalClasspath('src/main/groovy')
            removeAction('DELETE')
        }
        dsl {
            external('views/baremetal_view.groovy')
            removeViewAction('DELETE')
        }
    }
}
