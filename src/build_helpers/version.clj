;;; version.clj --- Compute versions using git metadata -*- mode: clojure -*-

(ns build-helpers.version
  (:require [clojure.tools.build.api :as b]
            [clojure.string :as str]))

(defn safe-git
  "Runs git-process and returns trimmed output or nil if git fails."
  [args]
  (try
    (some-> (b/git-process {:git-args args :capture :out})
            str/trim
            not-empty)
    (catch Exception _ nil)))

(defn tag []
  ;; Try to get the most recent tag; fall back if none exist.
  (or (safe-git ["describe" "--tags" "--abbrev=0"])
      "v0.1.0"))

(defn commit-count []
  ;; Count commits on HEAD; fall back to 0 if repo is empty or shallow.
  (or (safe-git ["rev-list" "--count" "HEAD"])
      "0"))

(defn version-string []
  (str (tag) "+" (commit-count)))
