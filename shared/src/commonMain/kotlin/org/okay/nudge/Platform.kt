package org.okay.nudge

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform