import SwiftUI

/// Native NavigationStack - navigation itself is NOT shared. Only the
/// ViewModel + data/domain layers come from the KMP `Shared` framework.
struct AppNavigation: View {
    var body: some View {
        NavigationStack {
            ProductListView()
                .navigationDestination(for: Int.self) { productId in
                    ProductDetailView(productId: productId)
                }
        }
    }
}
