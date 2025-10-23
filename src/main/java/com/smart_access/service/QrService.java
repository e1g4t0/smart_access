package com.smart_access.service;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class QrService {
    private static final String GARBAGE_STRING = "AaBbCcDdEeFfGgHhIiJjKkLlMmNnOoPpQqRrSsTtUuVvWwXxYyZz!@#&_-";

    @Autowired
    private Random rand;

    public BufferedImage generateQRCodeImage(Long myNumber, int width, int height) throws Exception {
        QRCodeWriter qrCodeWriter = new QRCodeWriter();
        BitMatrix byteMatrix = qrCodeWriter.encode(encodeId(myNumber), BarcodeFormat.QR_CODE, width, height);

        int matrixWidth = byteMatrix.getWidth();
        BufferedImage image = new BufferedImage(matrixWidth, matrixWidth, BufferedImage.TYPE_INT_RGB);
        image.createGraphics();

        Graphics2D graphics = (Graphics2D) image.getGraphics();
        graphics.setColor(java.awt.Color.WHITE);
        graphics.fillRect(0, 0, matrixWidth, matrixWidth);

        graphics.setColor(java.awt.Color.BLACK);

        for (int i = 0; i < matrixWidth; i++) {
            for (int j = 0; j < matrixWidth; j++) {
                if (byteMatrix.get(i, j)) {
                    graphics.fillRect(i, j, 1, 1);
                }
            }
        }

        return image;
    }

    private String encodeId(Long decimalNumber) throws Exception {
        if (decimalNumber >= 268435456)
        {
            throw new Exception("decimalNumber must be less than 268 435 456");
        }

        String binaryNumber = generateBinaryStringFromLong(decimalNumber); // переводим в двоичную систему
        String binaryNumberWithMask = addRandomBits(binaryNumber);// добавить ЛИШНИЕ биты по маске
        long decimalNumberWithMask = convertBinaryStringToDecimal(binaryNumberWithMask); // переводим в десятичную систему
        String result = addGarbageToNumber(decimalNumberWithMask); // добавить МУСОРНЫЕ символы и знаки
        return result;
    }

    private String generateBinaryStringFromLong(Long decimalNumber){

        StringBuilder binaryAsStringBuilder = new StringBuilder();
        for(int i = 0; i < 64; i++){

            long bitAt = 1L << i;

            if ((bitAt & decimalNumber) == bitAt){
                binaryAsStringBuilder.append("1");
            } else {
                binaryAsStringBuilder.append("0");
            }
        }

        binaryAsStringBuilder.reverse();

        String binaryNumberAsStringWithLeadingZeros = String.valueOf(binaryAsStringBuilder);

        int indexOfFirstOne = binaryNumberAsStringWithLeadingZeros.indexOf("1");
        return indexOfFirstOne != -1 ? binaryNumberAsStringWithLeadingZeros.substring(indexOfFirstOne) : new String("0");
    }

    private String addRandomBits(String binaryNumber) {
        StringBuilder result = new StringBuilder();
        String mask = "1111111111111111111110110111010111";

        int maskIndex = mask.length() - 1;

        for (int i = binaryNumber.length() - 1; i >= 0; i--) {
            if (maskIndex < 0) result.append('0');
            else if (mask.charAt(maskIndex) == '0')
            {
                int randomBit = rand.nextInt(2);
                result.append(randomBit);
                i++;
            } else {
                result.append(binaryNumber.charAt(i));
            }

            maskIndex--;
        }

        result.reverse();

        return result.toString();
    }

    private long convertBinaryStringToDecimal(String binaryNumber)
    {
        long result = 0L;

        int binaryNumberLength = binaryNumber.length();
        for (int i = 0; i < binaryNumberLength; i++) {

            int bitAtDigit = binaryNumber.charAt(i) - '0';

            result += (long) bitAtDigit << (binaryNumberLength - 1 - i);
        }

        return result;
    }

    private String addGarbageToNumber(long number)
    {
        // Преобразуем число в строку
        String numberAsString = String.valueOf(number);

        // StringBuilder для построения результата
        StringBuilder result = new StringBuilder();

        // Итерируемся по каждому символу в строке числа

        int lengthOfGarbageString = GARBAGE_STRING.length();
        for (char c :
                numberAsString.toCharArray()) {
            result.append(c);

            int randomIndexOfGarbageString = rand.nextInt(lengthOfGarbageString);
            result.append(GARBAGE_STRING.charAt(randomIndexOfGarbageString));
        }

        return String.valueOf(result);
    }

}
