package io.agora.flexmeetingcoredemo.data

/**
 * @author chenbinhang@agora.io</p>
 * Create on  2024/12/30
 * @constructor :音频状态
 */
enum class FcrAudioVideoState {
    /**
     * 已连接
     */
    CONNECTED,

    /**
     * 已断开
     */
    DISCONNECTED,

    /**
     * 错误
     */
    ERROR,
}