package pe.com.mipichanga.dataaccess.infrastructure.communication.common

data class Thumbnail(val width: Int, val height: Int) {

    constructor(size: Int) : this(size, size)

}