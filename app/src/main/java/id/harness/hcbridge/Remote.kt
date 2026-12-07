package id.harness.hcbridge

import android.util.Log
import java.net.HttpURLConnection
import java.net.URL

/**
 * 远端健康 MCP（NAS 上的 hc-health-mcp）连通性检查。
 * 不依赖 token 也能判活：无 token 时服务返回 401 = "活着但没授权"。
 */
object Remote {

    data class Check(
        val reachable: Boolean,
        val code: Int,
        val ms: Long,
        val tools: Int,      // 带 token 时才拿到
        val note: String
    )

    fun check(url: String, token: String?, timeoutMs: Int = 8000): Check =
        Check(false, 0, 0, 0, "本地同步版已禁用远端服务")
}
