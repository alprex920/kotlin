package com.example.lab1

fun fillSentences(): Pair<String, String> {
    val sentence1 = "Убить, нельзя помиловать!"
    val sentence2 = "Убить нельзя, помиловать!"
    return Pair(sentence1, sentence2)
}
fun longestCommonWord(sentence1: String, sentence2: String): String? {
    val cleanSentence1 = sentence1.replace("\\p{Punct}".toRegex(), "")
    val cleanSentence2 = sentence2.replace("\\p{Punct}".toRegex(), "")

    val words1 = cleanSentence1.split(" ")
        .map { it.trim() }
        .map {it.replace("!","")}
        .map {it.replace("?","")}
        .map {it.replace(".","")}
    val words2 = cleanSentence2.split(" ")
        .map { it.trim() }
        .map {it.replace("!","")}
        .map {it.replace("?","")}
        .map {it.replace(".","")}

    val commonWords = words1.intersect(words2)

    return commonWords.maxByOrNull { it.length }
}