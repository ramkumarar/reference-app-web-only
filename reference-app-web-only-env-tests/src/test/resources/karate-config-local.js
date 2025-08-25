function fn() {
    let port = karate.properties['karate.port'] || '8080'
    let config = karate.callSingle('classpath:karate-config.js');
    config.baseUrl='http://localhost:' + port;

    return config;
}