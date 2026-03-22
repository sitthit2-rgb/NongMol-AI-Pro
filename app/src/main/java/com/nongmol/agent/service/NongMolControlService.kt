package com.nongmol.agent.service
import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent

class NongMolControlService : AccessibilityService() {
    override fun onAccessibilityEvent(event: AccessibilityEvent?) {}
    override fun onInterrupt() {}
    
    fun performClick(x: Int, y: Int) {
        // Logic สำหรับการจำลองการคลิกตามพิกัดที่ AI สั่ง
    }
}
