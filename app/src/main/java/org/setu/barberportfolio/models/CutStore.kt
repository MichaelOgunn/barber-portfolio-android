package org.setu.barberportfolio.models

interface CutStore {
    fun findAll(): List<CutStyle>
    fun create(cut: CutStyle)
    fun update(cut: CutStyle): Boolean
    fun delete(id: Long): Boolean
    fun findOne(id: Long): CutStyle?
    fun deleteALl()
}