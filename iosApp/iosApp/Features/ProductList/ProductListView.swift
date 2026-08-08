import SwiftUI
import Shared

struct ProductListView: View {
    @StateObject private var wrapper = ProductListViewModelWrapper()

    var body: some View {
        content
            .navigationTitle("Products")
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
            List(success.products, id: \.id) { product in
                NavigationLink(value: Int(product.id)) {
                    ProductRow(product: product)
                }
            }
            .listStyle(.plain)
        }
    }
}

private struct ProductRow: View {
    let product: Product

    var body: some View {
        HStack(spacing: 12) {
            AsyncImage(url: URL(string: product.imageUrl)) { phase in
                if let image = phase.image {
                    image.resizable().aspectRatio(contentMode: .fit)
                } else {
                    Color.gray.opacity(0.15)
                }
            }
            .frame(width: 56, height: 56)
            .clipShape(RoundedRectangle(cornerRadius: 8))

            VStack(alignment: .leading, spacing: 4) {
                Text(product.title)
                    .font(.headline)
                    .lineLimit(2)
                Text("$\(String(format: "%.2f", product.price))")
                    .font(.subheadline)
                    .foregroundStyle(.secondary)
            }
        }
        .padding(.vertical, 4)
    }
}

struct ErrorStateView: View {
    let message: String
    let onRetry: () -> Void

    var body: some View {
        VStack(spacing: 16) {
            Text("Something went wrong")
                .font(.headline)
            Text(message)
                .font(.subheadline)
                .foregroundStyle(.secondary)
                .multilineTextAlignment(.center)
            Button("Retry", action: onRetry)
                .buttonStyle(.borderedProminent)
        }
        .padding(24)
    }
}
