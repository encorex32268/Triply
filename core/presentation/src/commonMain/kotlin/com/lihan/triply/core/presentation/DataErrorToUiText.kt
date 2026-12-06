package com.lihan.triply.core.presentation

import com.lihan.triply.core.domain.DataError
import triply.core.presentation.generated.resources.Res
import triply.core.presentation.generated.resources.error_bad_request
import triply.core.presentation.generated.resources.error_conflict
import triply.core.presentation.generated.resources.error_disk_full
import triply.core.presentation.generated.resources.error_forbidden
import triply.core.presentation.generated.resources.error_no_internet
import triply.core.presentation.generated.resources.error_not_found
import triply.core.presentation.generated.resources.error_payload_too_large
import triply.core.presentation.generated.resources.error_request_timeout
import triply.core.presentation.generated.resources.error_serialization
import triply.core.presentation.generated.resources.error_server
import triply.core.presentation.generated.resources.error_service_unavailable
import triply.core.presentation.generated.resources.error_too_many_requests
import triply.core.presentation.generated.resources.error_unauthorized
import triply.core.presentation.generated.resources.error_unknown

fun DataError.toUiText(): UiText {
    return when (this) {
        DataError.Network.BAD_REQUEST -> UiText.Resource(Res.string.error_bad_request)
        DataError.Network.REQUEST_TIMEOUT -> UiText.Resource(Res.string.error_request_timeout)
        DataError.Network.UNAUTHORIZED -> UiText.Resource(Res.string.error_unauthorized)
        DataError.Network.FORBIDDEN -> UiText.Resource(Res.string.error_forbidden)
        DataError.Network.NOT_FOUND -> UiText.Resource(Res.string.error_not_found)
        DataError.Network.CONFLICT -> UiText.Resource(Res.string.error_conflict)
        DataError.Network.TOO_MANY_REQUESTS -> UiText.Resource(Res.string.error_too_many_requests)
        DataError.Network.NO_INTERNET -> UiText.Resource(Res.string.error_no_internet)
        DataError.Network.PAYLOAD_TOO_LARGE -> UiText.Resource(Res.string.error_payload_too_large)
        DataError.Network.SERVER_ERROR -> UiText.Resource(Res.string.error_server)
        DataError.Network.SERVICE_UNAVAILABLE -> UiText.Resource(Res.string.error_service_unavailable)
        DataError.Network.SERIALIZATION -> UiText.Resource(Res.string.error_serialization)
        DataError.Network.UNKNOWN -> UiText.Resource(Res.string.error_unknown)
        DataError.Local.DISK_FULL -> UiText.Resource(Res.string.error_disk_full)
        DataError.Local.NOT_FOUND -> UiText.Resource(Res.string.error_not_found)
        DataError.Local.UNKNOWN -> UiText.Resource(Res.string.error_unknown)
    }
}
