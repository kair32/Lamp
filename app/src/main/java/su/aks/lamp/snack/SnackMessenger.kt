package su.aks.lamp.snack

import android.util.Log
import androidx.compose.runtime.compositionLocalOf
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class SnackMessenger(
    private val publish: (message: String) -> Unit,
) : Messenger {

    override fun publishError(message: String) {
        publish(message)
    }

    override fun publishInfo(
        message: String
    ) {
        publishError(message)
    }
}

interface Messenger {
    fun publishError(message: String)
    fun publishInfo(message: String)
}

private class DefaultPublisher : Messenger {
    private val scope = CoroutineScope(Dispatchers.Default)
    override fun publishError(message: String) {
        scope.launch { Log.e("LAMP-MESSAGE", message) }
    }

    override fun publishInfo(
        message: String,
    ) {
        scope.launch { Log.i("LAMP-MESSAGE", message) }
    }
}

val LocalMessenger = compositionLocalOf<Messenger> { DefaultPublisher() }