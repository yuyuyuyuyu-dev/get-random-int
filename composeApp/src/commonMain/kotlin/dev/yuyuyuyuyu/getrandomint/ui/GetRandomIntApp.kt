package dev.yuyuyuyuyu.getrandomint.ui

import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalUriHandler
import com.mikepenz.aboutlibraries.ui.compose.produceLibraries
import dev.yuyuyuyuyu.getrandomint.di.domainModule
import dev.yuyuyuyuyu.getrandomint.di.uiModule
import dev.yuyuyuyuyu.getrandomint.ui.getRandomInt.GetRandomInt
import dev.yuyuyuyuyu.mycomposables.LittleDivaTheme
import dev.yuyuyuyuyu.mycomposables.MyScaffold
import getrandomint.composeapp.generated.resources.Res
import getrandomint.composeapp.generated.resources.app_name
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.KoinApplication

@Composable
@Preview
fun GetRandomIntApp() {
    val focusManager = LocalFocusManager.current
    val uriHandler = LocalUriHandler.current

    val libraries by produceLibraries {
        Res.readBytes("files/aboutlibraries.json").decodeToString()
    }

    KoinApplication(
        application = {
            printLogger()
            modules(uiModule, domainModule)
        },
    ) {
        LittleDivaTheme {
            MyScaffold(
                title = stringResource(Res.string.app_name),
                libraries = libraries,
                modifier =
                    Modifier.pointerInput(focusManager) {
                        detectTapGestures { focusManager.clearFocus() }
                    },
                onSourceCodeButtonClick = {
                    uriHandler.openUri("https://github.com/yuyuyuyuyu-dev/get-random-int")
                },
            ) { innerPadding ->
                GetRandomInt(modifier = Modifier.padding(innerPadding))
            }
        }
    }
}
