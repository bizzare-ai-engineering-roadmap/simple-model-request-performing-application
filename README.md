### Simple Request to LLM Application

Simple application that provided code that can perform a requests to LLM and then display response with UI that constructed via **Thymeleaf**

Basically this application works with Ollama local models. So to run this app you must perform several required steps:
1. Choose local model and run it via 
```bash
ollama run <your_model_name>
```
2. After you choose model and run it, it's time to configure application, so go to the `application.yaml` and change config:
```yaml
spring:
  application:
    name: simple-request-application
  ai:
    ollama:
      chat:
        model: <your_model_name>

application:
  system-prompt: <your_system_prompt>
```

3. Run application and go to `http://localhost:8080`. So now you can perform requests to your local model via Java Spring application
