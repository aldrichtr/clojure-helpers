
(ns build-helpers.version
  (:require [clojure.tools.build.api :as b]
            [clojure.string :as str]))

(defn tag []
  (str/trim
   (b/git-process {:git-args ["describe" "--tags" "--abbrev=0"]
                   :capture :out})))

(defn commit-count []
  (str/trim
   (b/git-process {:git-args ["rev-list" "--count" "HEAD"]
                   :capture :out})))

(defn version-string []
  (str (tag) "+" (commit-count)))
