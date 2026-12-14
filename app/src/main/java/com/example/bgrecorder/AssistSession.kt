package com.example.bgrecorder

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.service.voice.VoiceInteractionSession

/**
 * 전원 버튼을 길게 누르면 호출된다. 화면 없이 녹화를 시작/중지하는
 * 투명 화면(QuickRecordActivity)을 띄우고 바로 사라진다.
 */
class AssistSession(context: Context) : VoiceInteractionSession(context) {

    override fun onShow(args: Bundle?, showFlags: Int) {
        super.onShow(args, showFlags)
        val intent = Intent(context, QuickRecordActivity::class.java)
            .setAction(QuickRecordActivity.ACTION_TOGGLE)
        startAssistantActivity(intent)
        hide()
    }
}
