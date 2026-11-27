package com.example.testagenticaisteup.core.ui

import com.example.testagenticaisteup.core.common.result.DataError

/** Maps a data-layer error to a user-facing message. */
fun DataError.asUiText(): UiText =
    UiText.StringResource(
        when (this) {
            is DataError.Network -> {
                when (this) {
                    DataError.Network.NO_INTERNET -> R.string.error_no_internet
                    DataError.Network.REQUEST_TIMEOUT -> R.string.error_request_timeout
                    DataError.Network.UNAUTHORIZED -> R.string.error_unauthorized
                    DataError.Network.FORBIDDEN -> R.string.error_forbidden
                    DataError.Network.NOT_FOUND -> R.string.error_not_found
                    DataError.Network.CONFLICT -> R.string.error_conflict
                    DataError.Network.TOO_MANY_REQUESTS -> R.string.error_too_many_requests
                    DataError.Network.SERVER -> R.string.error_server
                    DataError.Network.SERIALIZATION -> R.string.error_serialization
                    DataError.Network.UNKNOWN -> R.string.error_unknown
                }
            }

            is DataError.Local -> {
                when (this) {
                    DataError.Local.DISK_FULL -> R.string.error_disk_full
                    DataError.Local.NOT_FOUND -> R.string.error_local_not_found
                    DataError.Local.UNKNOWN -> R.string.error_unknown
                }
            }
        },
    )
