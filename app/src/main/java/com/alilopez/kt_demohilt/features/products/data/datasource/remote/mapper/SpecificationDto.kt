package com.alilopez.kt_demohilt.features.products.data.datasource.remote.mapper
import com.alilopez.kt_demohilt.features.products.data.datasource.remote.model.SpecificationDto
import com.alilopez.kt_demohilt.features.products.domain.entities.Specification


fun SpecificationDto.toDomain(): Specification {
    return Specification(
        id = this.id_especificacion,
        key = this.clave,
        value = this.valor
    )
}