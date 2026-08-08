import Shared

/// Thin Swift-facing accessor. `IosKoinHelper` is a Kotlin `object` in
/// iosMain, exposed here as `IosKoinHelper.shared` by the Kotlin/Native
/// object-singleton convention (SKIE keeps this ergonomic).
typealias KoinHelper = IosKoinHelper
