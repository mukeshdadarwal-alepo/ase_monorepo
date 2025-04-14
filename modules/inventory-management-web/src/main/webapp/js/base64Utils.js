function base64EncodeUTF8(str) {
    return btoa(unescape(encodeURIComponent(str)));
}