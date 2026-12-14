package com.example.bgrecorder

import android.content.Intent
import android.speech.RecognitionService

/**
 * 어시스턴트 앱 목록에 나오려면 음성 인식 서비스 항목이 필요해서 넣은 빈 껍데기.
 * 실제로 음성 인식은 하지 않는다.
 */
class StubRecognitionService : RecognitionService() {
    override fun onStartListening(recognizerIntent: Intent?, listener: Callback?) {}
    override fun onCancel(listener: Callback?) {}
    override fun onStopListening(listener: Callback?) {}
}
