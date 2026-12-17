package org.mathieu.cleanrmapi.domain.models.location


/**
 * Represents a preview of pieces of information relative to the location. It does not contain the part about residents.
 *
 * @property id The unique identifier for the location.
 * @property name The name of the location.
 * @property type The type or category of the location.
 * @property dimension The specific dimension or universe where this location exists.
 */
data class LocationPreview(
    val id: Int,
    val name: String,
    val type: String,
    val dimension: String
)