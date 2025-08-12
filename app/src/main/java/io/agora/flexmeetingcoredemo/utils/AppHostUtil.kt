package io.agora.flexmeetingcoredemo.utils

import io.agora.core.common.helper.SPreferenceManager
import io.agora.core.common.http.bean.FcrRegion
import io.agora.core.common.http.bean.FcrRegionUtils
import io.agora.core.common.http.core.CoreHostUtils
import io.agora.core.common.http.utils.FcrHttpEnv
import io.agora.core.common.utils.CommonConstants

/**
 * date : 2022/9/13
 * description : Demo层域名
 */
object AppHostUtil {
    const val KEY_SP_NICKNAME = "flex.nickname"
    const val KEY_SP_REGION = "flex.region"
    const val KEY_SP_USER_INFO = "flex.u"
    const val LOCALE_LANGUAGE = "flex.language"
    const val LOCALE_AREA = "flex.country"

    /**
     * 课前域名
     */
    fun getAppHostUrl(): String {
        val region = SPreferenceManager.get(KEY_SP_REGION, FcrRegion.CN.value)
        return getAppHostUrl(region)
    }

    fun getAppHostUrl(region: String): String {
        if (CoreHostUtils.isTestMode()) {
            val reg = FcrRegionUtils.getAppRegion(region)
            val env =
                SPreferenceManager.getObject(CommonConstants.KEY_SP_ENV, FcrHttpEnv::class.java) ?: FcrHttpEnv.PROD

            return when (env) {
                FcrHttpEnv.TEST, FcrHttpEnv.DEV, FcrHttpEnv.PRIVATE -> {
                    env.appHost
                }

                FcrHttpEnv.PRE -> {
                    if (region.equals(FcrRegion.CN.value, ignoreCase = true)) {
                        String.format(env.appHost, "bj2")
                    } else {
                        String.format(env.appHost, "la3")
                    }
                }

                else ->   String.format(env.appHost, reg)

            }
        } else {
            return String.format(FcrHttpEnv.PROD.appHost, FcrRegionUtils.getAppRegion(region))
        }
    }
}