package org.boozallen.plugins.jte.init.primitives.injectors

import java.util.concurrent.ConcurrentHashMap

/**
 * Simple cache for compiled {@link StepWrapperScript} classes.
 * Allows scripts to be compiled once and reused across executions.
 */
class StepWrapperScriptCache {

    private static final ConcurrentHashMap<String, Class> CACHE = new ConcurrentHashMap<>()

    static StepWrapperScript getOrCompile(String key, Closure<StepWrapperScript> compiler){
        Class cached = CACHE.get(key)
        if(cached){
            return (StepWrapperScript) cached.newInstance()
        }
        StepWrapperScript script = compiler.call()
        CACHE.put(key, script.getClass())
        return script
    }

    static void clear(){
        CACHE.clear()
    }
}
