import Foundation
import Shared

@MainActor
final class ProductListViewModelWrapper: ObservableObject {

    @Published var state: ProductListUiState = ProductListUiStateLoading.shared

    private let viewModel: ProductListViewModel

    init(viewModel: ProductListViewModel = IosKoinHelper.shared.productListViewModel()) {
        self.viewModel = viewModel
        observeState()
    }

    private func observeState() {
        Task { [weak self] in
            guard let self else { return }
            // SKIE exposes Kotlin's StateFlow as an AsyncSequence.
            for await value in self.viewModel.uiState {
                self.state = value
            }
        }
    }

    func reload() {
        viewModel.loadProducts()
    }
}
