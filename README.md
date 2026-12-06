## Simple Code Analyzer with Ollama

<img width="623" height="459" alt="java_ai" src="https://github.com/user-attachments/assets/ecf00b7c-cc5f-4fd2-98d7-e68712e752f1" />

The application Java AI is a simple tool with which one can check, change or analyze a Java class using AI.<br>
A prerequisite is that one has access to an instance of Ollama, with a approbriate code model.<br>
The application was tested with a local Ollama and the model ‘qwen2.5-coder:14b’.<br>
Both graphics card and the model must be supported by Ollama – otherwise it will not work.<br>

In order for the application to run, an Ollama installation is required, which is not part of this application.
In my test, I used Ollama with Docker.

* Creating container:
``docker run -d --gpus=all -v ollama_volume:/root/.ollama -p 11434:11434 -e OLLAMA_CONTEXT_LENGTH=32768 --name ollama ollama/ollama:latest``<br>
* Adding model to container:
``docker exec -it ollama ollama pull qwen2.5-coder:14b``<br>

Caution: The model download may take several hours!<br>

The java class CodeReviewFrame (see soruces) implements a simple UI and utilizes *hardcoded ‘Default’ settings* in this initial version.<br>
```url: http://localhost:11434/api/generate```<br>
```model: qwen2.5-coder:14b```<br>
```numCtx: 8192``` <br>
The numCtx value requires sufficient graphics card memory.
