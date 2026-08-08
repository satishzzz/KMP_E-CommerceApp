import SwiftUI
import Shared

@main
struct iOSApp: App {

    init() {
        // Single Koin start point, shared with Android via commonMain's initKoin().
        IosKoinHelper.shared.doInitKoin()
    }

    var body: some Scene {
        WindowGroup {
            AppNavigation()
        }
    }
}
