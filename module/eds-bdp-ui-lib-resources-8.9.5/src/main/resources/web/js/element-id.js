/*
 * Copyright 2023 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

let idx = 0

function createElementId(name) {
    idx++
    return this.cleanupStringForId(name) + "--" + idx
    // after update to newer javafx version 17.0.7
    // return this.cleanupStringForId(name) + "--" + crypto.randomUUID()
}

function cleanupStringForId(text) {
    if (text !== undefined)
        return text.replaceAll(" ", "-").toLowerCase()
    else
        return ""
}