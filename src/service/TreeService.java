package com.kalya.arborealarchive_backend.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.kalya.arborealarchive_backend.dto.TreeResponseDTO;
import com.kalya.arborealarchive_backend.dto.TreeSummaryDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class TreeService {

	@Value("${trefle.token}")
	private String trefleToken;

	private final RestTemplate rest = new RestTemplate();
	private final ObjectMapper mapper = new ObjectMapper();

	public List<TreeSummaryDTO> getTrees(String category, String search) {
		try {
			StringBuilder sb = new StringBuilder("https://trefle.io/api/v1/plants?token=").append(trefleToken).append("&page=1&limit=50");
			if (search != null && !search.isEmpty()) {
				sb.append("&q=").append(URLEncoder.encode(search, StandardCharsets.UTF_8.toString()));
			}
			if (category != null && !category.isEmpty()) {
				sb.append("&filter[family]=").append(URLEncoder.encode(category, StandardCharsets.UTF_8.toString()));
			}

			String resp = rest.getForObject(sb.toString(), String.class);
			JsonNode root = mapper.readTree(resp);
			JsonNode data = root.path("data");
			List<TreeSummaryDTO> out = new ArrayList<>();
			if (data.isArray()) {
				for (JsonNode n : data) {
					Long id = n.path("id").asLong();
					String common = n.path("common_name").asText(null);
					String scientific = n.path("scientific_name").asText(null);
					String image = n.path("image_url").asText(null);
					out.add(new TreeSummaryDTO(id, common, scientific, image));
				}
			}
			return out;
		} catch (Exception e) {
			throw new RuntimeException("Failed to fetch trees from Trefle", e);
		}
	}

	public TreeResponseDTO getTreeById(Long treeId) {
		try {
			String url = "https://trefle.io/api/v1/plants/" + treeId + "?token=" + trefleToken;
			String resp = rest.getForObject(url, String.class);
			JsonNode n = mapper.readTree(resp).path("data");
			if (n.isMissingNode()) return null;

			Long id = n.path("id").asLong();
			String common = n.path("common_name").asText(null);
			String scientific = n.path("scientific_name").asText(null);
			String family = n.path("family").asText(null);
			String image = n.path("image_url").asText(null);
			String description = n.path("bibliography").asText(null);

			List<String> distributions = new ArrayList<>();
			JsonNode dist = n.path("distribution");
			if (dist.isArray()) {
				for (JsonNode d : dist) distributions.add(d.asText(null));
			}

			return new TreeResponseDTO(id, common, scientific, family, image, description, distributions);
		} catch (Exception e) {
			throw new RuntimeException("Failed to fetch tree details from Trefle", e);
		}
	}

	public List<String> getAllCategories() {
		try {
			String url = "https://trefle.io/api/v1/plants?token=" + trefleToken + "&page=1&limit=50";
			String resp = rest.getForObject(url, String.class);
			JsonNode root = mapper.readTree(resp);
			JsonNode data = root.path("data");
			Set<String> families = new HashSet<>();
			if (data.isArray()) {
				for (JsonNode n : data) {
					String family = n.path("family").asText(null);
					if (family != null) families.add(family);
				}
			}
			return new ArrayList<>(families);
		} catch (Exception e) {
			throw new RuntimeException("Failed to fetch categories from Trefle", e);
		}
	}
}

