package com.example.bgrecorder

import android.service.voice.VoiceInteractionService

/**
 * 기본 디지털 어시스턴트로 등록되면, 전원 버튼 길게 누르기가 이 앱으로 연결된다.
 * 실제 동작은 AssistSession 에서 한다.
 */
class AssistService : VoiceInteractionService()
