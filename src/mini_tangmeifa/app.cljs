(ns mini-tangmeifa.app)

(defn init []
  (js/App (clj->js {:globalData {}
                    :onLaunch (fn [] (js/console.log "App launched!"))})))

(init)
