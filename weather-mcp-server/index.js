import { Server } from "@modelcontextprotocol/sdk/server/index.js";
import { StdioServerTransport } from "@modelcontextprotocol/sdk/server/stdio.js";

import {
  ListToolsRequestSchema,
  CallToolRequestSchema
} from "@modelcontextprotocol/sdk/types.js";

import axios from "axios";

const server = new Server(
  {
    name: "weather-mcp-server",
    version: "1.0.0"
  },
  {
    capabilities: {
      tools: {}
    }
  }
);

// ✅ LIST TOOLS
server.setRequestHandler(ListToolsRequestSchema, async () => {
  return {
    tools: [
      {
        name: "getCurrentWeather",
        description: "Retorna a temperatura e umidade atual de qualquer cidade. Use quando o usuário perguntar sobre clima, temperatura ou tempo.",
        inputSchema: {
          type: "object",
          properties: {
            latitude: { type: "number" },
            longitude: { type: "number" }
          },
          required: ["latitude", "longitude"]
        }
      }
    ]
  };
});

// ✅ CALL TOOL
server.setRequestHandler(CallToolRequestSchema, async (request) => {
  const { name, arguments: args } = request.params;

  if (name === "getCurrentWeather") {
    const { latitude, longitude } = args;

    const response = await axios.get(
      "http://localhost:8080/weather/current",
      {
        params: {
          lat: latitude,
          lon: longitude
        }
      }
    );

    return {
      content: [
        {
          type: "text",
          text: JSON.stringify(response.data)
        }
      ]
    };
  }

  throw new Error("Tool not found");
});

// 🔌 START
const transport = new StdioServerTransport();
await server.connect(transport);