package org.setu.barberportfolio.models

import java.util.concurrent.atomic.AtomicLong

class CutMemStore : CutStore {
    //findAll, create, update, delete and findOne
    private val cuts = ArrayList<CutStyle>()
    private val lastId = AtomicLong(0L)

    override fun findAll(): List<CutStyle>{
        return cuts
    }
    override fun create (cut : CutStyle) {
        cut.id = lastId.incrementAndGet()
        cuts.add(cut)
    }

    override fun findOne(id: Long): CutStyle? {
        return cuts.find{p-> p.id == id}
    }
    override fun update(cut: CutStyle): Boolean{
        val foundCut = findOne(cut.id)
        return if(foundCut!=null){
            foundCut.styleName=cut.styleName
            foundCut.notes= cut.notes
            foundCut.date=cut.date
            foundCut.imageUri= cut.imageUri
            foundCut.latitude= cut.latitude
            foundCut.longitude= cut.longitude
            true
        }else{
        false }
    }
    override fun delete(id: Long): Boolean{
        val foundCut = findOne(id)
        return if (foundCut!= null){
            cuts.remove(foundCut)
            true
        }else{
            false
        }
    }
    override fun deleteALl() {
        cuts.clear()
    }

}