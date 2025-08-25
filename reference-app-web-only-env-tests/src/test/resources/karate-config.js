function fn() {
    let config = {};
    karate.configure('connectTimeout', 2000);
    karate.configure('readTimeout', 2000);
    return config;
}