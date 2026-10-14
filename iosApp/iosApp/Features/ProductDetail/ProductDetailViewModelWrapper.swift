import Foundation
import Shared

@MainActor
final class ProductDetailViewModelWrapper: ObservableObject {

    @Published var state: ProductDetailUiState = ProductDetailUiStateLoading.shared

    private let viewModel: ProductDetailViewModel

    init(productId: Int) {
        self.viewModel = IosKoinHelper.shared.productDetailViewModel(productId: Int32(productId))
        observeState()
    }

    private func observeState() {
        Task { [weak self] in
            guard let self else { return }
            for await value in self.viewModel.uiState {
                self.state = value
            }
        }
    }

    func reload() {
        viewModel.loadProduct()
    }
}
