import SwiftUI
import Shared

struct ProductDetailView: View {
    @StateObject private var wrapper: ProductDetailViewModelWrapper

    init(productId: Int) {
        _wrapper = StateObject(wrappedValue: ProductDetailViewModelWrapper(productId: productId))
    }

    var body: some View {
        content
            .navigationTitle("Product Detail")
            .navigationBarTitleDisplayMode(.inline)
    }

    @ViewBuilder
    private var content: some View {
        switch onEnum(of: wrapper.state) {
        case .loading:
            ProgressView()

        case .error(let error):
            ErrorStateView(message: error.message) {
                wrapper.reload()
            }

        case .success(let success):
            ScrollView {
                VStack(alignment: .leading, spacing: 12) {
                    AsyncImage(url: URL(string: success.product.imageUrl)) { phase in
                        if let image = phase.image {
                            image.resizable().aspectRatio(contentMode: .fit)
                        } else {
                            Color.gray.opacity(0.15)
                        }
                    }
                    .frame(maxWidth: .infinity)
                    .frame(height: 240)

                    Text(success.product.title)
                        .font(.title2).bold()

                    Text("$\(String(format: "%.2f", success.product.price))")
                        .font(.title3)

                    Text(success.product.category.capitalized)
                        .font(.caption)
                        .padding(.horizontal, 10)
                        .padding(.vertical, 4)
                        .background(Color.gray.opacity(0.15))
                        .clipShape(Capsule())

                    Text("Rating: \(success.product.rating.rate, specifier: "%.1f") (\(success.product.rating.count) reviews)")
                        .font(.subheadline)
                        .foregroundStyle(.secondary)

                    Divider()

                    Text(success.product.description)
                        .font(.body)
                }
                .padding()
            }
        }
    }
}
