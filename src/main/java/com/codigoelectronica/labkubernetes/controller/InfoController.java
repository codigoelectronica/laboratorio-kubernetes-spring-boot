package com.codigoelectronica.labkubernetes.controller;

import java.lang.management.ManagementFactory;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.codigoelectronica.labkubernetes.config.AppProperties;

/**
 * Endpoints pensados para observar el comportamiento de Kubernetes:
 * qué pod responde (balanceo del Service), qué configuración recibió
 * (ConfigMap/Secret) y generación de carga para el HorizontalPodAutoscaler.
 */
@RestController
@RequestMapping("/api")
public class InfoController {

  private final AppProperties props;

	public InfoController(AppProperties props) {
		this.props = props;
	}

  @GetMapping("/saludo")
	public Map<String, String> saludo() {
		return Map.of("mensaje", props.mensaje(), "pod", hostname());
	}

	@GetMapping("/info")
	public Map<String, Object> info() {
		Map<String, Object> info = new LinkedHashMap<>();
		info.put("pod", hostname());
		info.put("ip", ip());
		info.put("nodo", env("NODE_NAME"));
		info.put("namespace", env("POD_NAMESPACE"));
		info.put("entorno", props.entorno());
		info.put("mensaje", props.mensaje());
		info.put("secretoConfigurado", !"no-configurada".equals(props.claveSecreta()));
		info.put("uptime", Duration.ofMillis(ManagementFactory.getRuntimeMXBean().getUptime()).toString());
		info.put("procesadores", Runtime.getRuntime().availableProcessors());
		info.put("memoriaMaximaMB", Runtime.getRuntime().maxMemory() / 1024 / 1024);
		return info;
	}

  private static String env(String name) {
		String v = System.getenv(name);
		return v != null ? v : "desconocido";
	}

  private static String hostname() {
		try {
			return InetAddress.getLocalHost().getHostName();
		}
		catch (UnknownHostException e) {
			return "desconocido";
		}
	}

  private static String ip() {
		try {
			return InetAddress.getLocalHost().getHostAddress();
		}
		catch (UnknownHostException e) {
			return "desconocida";
		}
	}

}
