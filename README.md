# 命令接收处理器

## 使用
```
java -jar SignalReceiver --config <配置文件路径> --port <端口> --log <日志路径>
```

```yaml
# 命令列表，自定义命令，然后一个命令下，有多个系统命令，就是请求调用可以执行多个系统命令
commands:
  clean_logs:
    description: "清理日志文件"
    steps:
      - rm -rf /var/log/myapp/*.log

  deploy:
    description: "部署到指定环境"
    params:
      env: "prod"
      path: "/opt/app/"
    steps:
      - echo "部署到 ${env} 环境..."
      - scp ./target/app.jar user@${env}-server:/opt/app/

  start_server:
    description: "启动服务器"
    params:
      port: 8080
    steps:
      - echo "启动服务端口：${port}"
      - java -jar ./target/server.jar --port=${port}ort}
```