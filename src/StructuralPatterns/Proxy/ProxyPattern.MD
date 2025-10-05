lets say there is a client, trying to access a particular functionality.
We introduce a layer before the microservice, this layer is called proxy.
The client talks to the proxy layer, and the proxy layer inturns talks to the microservices, the services respond to the request, and the response is given back to the client

let say we have a videodownloader class, client requests to download a video.
we send the video to him, now the server has downloaded the video.
A second client requests the same video to the server , now shall we re-download it, but this would be repetitive work. Or we can cache it, but whatever we do, this would be overhead.
So here proxy comes to our rescue

types of proxy...
Virtual Proxy: controls access to a resource that is expensive to create
protection Proxy: controls access based on permissions
Remote Proxy: controls access to an object located remotely
Smart Proxy: adds extra behaviour during access