
import Foundation
import Shared

@MainActor
final class ProfileViewModelWrapper: ObservableObject{
 @Published var state: ProfileUiState = ProfileUiState.Loading()
}