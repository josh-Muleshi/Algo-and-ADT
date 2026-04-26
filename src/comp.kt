import java.io.File

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
//fun main() {
//    val input = File("/home/joshmuleshi/IdeaProjects/I-comp/src/image.jpg")
//    val output = File("/home/joshmuleshi/IdeaProjects/I-comp/src/image_compressed.jpg")
//
//    println("📂 Répertoire courant: " + File(".").absolutePath)
//
//    if (!input.exists()) {
//        println("❌ Le fichier n'existe pas à : ${input.absolutePath}")
//        return
//    }
//
//
//    compressImageDesktop(input, output)
//}

//fun compressImageDesktop(
//    inputFile: File,
//    outputFile: File,
//    maxSizeKB: Int = 600,
//    initialScale: Double = 0.9,
//    minQuality: Float = 0.3f
//) {
//    var image = ImageIO.read(inputFile)
//    var scale = initialScale
//    var quality = 1.0f
//
//    while (true) {
//        val width = (image.width * scale).toInt()
//        val height = (image.height * scale).toInt()
//
//        val resized = BufferedImage(width, height, BufferedImage.TYPE_INT_RGB)
//        val g = resized.createGraphics()
//        g.drawImage(image.getScaledInstance(width, height, Image.SCALE_SMOOTH), 0, 0, null)
//        g.dispose()
//
//        val outputStream = ByteArrayOutputStream()
//        val writers = ImageIO.getImageWritersByFormatName("jpg")
//        val writer = writers.next()
//        val ios = ImageIO.createImageOutputStream(outputStream)
//        writer.output = ios
//
//        val params = writer.defaultWriteParam
//        if (params.canWriteCompressed()) {
//            params.compressionMode = javax.imageio.ImageWriteParam.MODE_EXPLICIT
//            params.compressionQuality = quality
//        }
//
//        writer.write(null, javax.imageio.IIOImage(resized, null, null), params)
//        writer.dispose()
//        ios.close()
//
//        val sizeKB = outputStream.size() / 1024
//        if (sizeKB <= maxSizeKB || quality <= minQuality) {
//            outputFile.writeBytes(outputStream.toByteArray())
//            println("✅ Compressé à $sizeKB Ko (qualité ${(quality * 100).toInt()}%, échelle ${(scale * 100).toInt()}%)")
//            break
//        }
//
//        quality -= 0.1f
//        if (quality < minQuality) {
//            scale -= 0.05
//            quality = 1.0f
//        }
//    }
//}