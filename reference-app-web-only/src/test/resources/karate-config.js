function fn() {
    let config = {};
    let port = karate.properties['karate.port'] || '8080'


    config = {
        baseUrl: 'http://localhost:' + port,
    }

    karate.configure('connectTimeout', 2000);
    karate.configure('readTimeout', 2000);
    return config;
}